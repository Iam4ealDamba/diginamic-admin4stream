"use client";

import WrapperComponent from "@/wrapper/wrapper";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC } from "react";

// ||||||||||||||||||||||||||||| HomePage Component ||||||||||||||||||||||||||||||||||||

interface IHomePageProps {}

const HomePage: FC<IHomePageProps> = ({}) => {
  // Return
  return (
    <WrapperComponent>
      <h1>DashBoard Page</h1>
    </WrapperComponent>
  );
};
export default HomePage;
