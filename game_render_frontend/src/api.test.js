/** @jest-environment node */
import { fetchImagesByKeyword } from "./api";

const originalFetch = global.fetch;
afterEach(() => {
  global.fetch = originalFetch;
  jest.restoreAllMocks();
});

test("search treats query delimiters as part of the keyword", async () => {
  const images = [{ imageID: 7 }];
  global.fetch = jest.fn().mockResolvedValue({ ok: true, json: async () => images });
  expect(await fetchImagesByKeyword("sky #2?")).toEqual(images);
  expect(global.fetch).toHaveBeenCalledWith(
    "http://localhost:8080/images/search/sky%20%232%3F"
  );
});

test("failed searches are not empty results", async () => {
  jest.spyOn(console, "error").mockImplementation(() => {});
  global.fetch = jest.fn().mockResolvedValue({ ok: false, status: 503 });
  await expect(fetchImagesByKeyword("sky")).rejects.toThrow("503");
});
