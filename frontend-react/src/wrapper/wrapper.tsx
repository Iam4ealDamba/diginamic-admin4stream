"use client";

// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC } from "react";
import WrapperHeader from "./header/wrapper.header";
import WrapperSidebar from "./sidebar/wrapper.sidebar";

// ||||||||||||||||||||||||||||| LayoutComponent Component ||||||||||||||||||||||||||||||||||||

interface ILayoutComponentProps {
  children: React.ReactNode;
}

const WrapperComponent: FC<ILayoutComponentProps> = ({ children }) => {
  // Return
  return (
    <div aria-label="app-container" className="flex h-full">
      <WrapperSidebar />
      <div aria-label="app-content" className="flex flex-col w-full h-full">
        <WrapperHeader />
        <main className="overflow-y-auto flex-1 px-10 py-4 gap-y-6">
          {children}
        </main>
      </div>
    </div>
  );
};
export default WrapperComponent;
