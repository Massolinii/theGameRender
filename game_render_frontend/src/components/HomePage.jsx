import React, { useState, useEffect } from "react";
import { Container } from "react-bootstrap";
import Hero from "./Hero";
import Quest from "./Quest";
import HomeCategories from "./HomeCategories";
import LearnToWriteHome from "./LearnToWriteHome";
import Search from "./Search";

function HomePage() {
  const [ready, setReady] = useState(false);

  useEffect(() => {
    setReady(true);
  }, []);

  return (
    <div>
      <Container fluid className="p-0">
        <Hero show={ready} />
        <Quest />
        <HomeCategories />
        <Search />
        <LearnToWriteHome />
      </Container>
    </div>
  );
}

export default HomePage;
