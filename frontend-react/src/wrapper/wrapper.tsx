"use client";

// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC, useEffect, useState } from "react";
import { hasCookie, getCookies } from "cookies-next";
import WrapperHeader from "./header/wrapper.header";
import WrapperSidebar from "./sidebar/wrapper.sidebar";
import TransitionComponent from "@/app/transition";
import { Provider } from "react-redux";
import { store } from "@/store/store";

// ||||||||||||||||||||||||||||| LayoutComponent Component ||||||||||||||||||||||||||||||||||||

interface ILayoutComponentProps {
  children: React.ReactNode;
}

const WrapperComponent: FC<ILayoutComponentProps> = ({ children }) => {
  // Hooks
  const [isTokenProvided, setIsTokenProvided] = useState(false);

  // Functions
  const checkToken = () => {
    const token = hasCookie("JTS");
    if (token) setIsTokenProvided(true);
    else location.href = "/signin";
  };

  // Effect
  useEffect(() => {
    checkToken();
  }, []);

  // Return
  return (
    isTokenProvided && (
      <div aria-label="app-container" className="flex h-full">
        <WrapperSidebar />
        <div aria-label="app-content" className="flex flex-col w-full h-full">
          <WrapperHeader />
          <main className="overflow-y-auto flex-1 px-10 py-4 gap-y-6">
            <TransitionComponent>{children}</TransitionComponent>
          </main>
        </div>
      </div>
    )
  );
};
export default WrapperComponent;
