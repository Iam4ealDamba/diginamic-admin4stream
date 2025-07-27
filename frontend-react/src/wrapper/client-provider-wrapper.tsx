"use client";

import { Provider } from "react-redux";
import { store } from "@/store/store";
import { FC } from "react";

interface ILayoutComponentProps {
  children: React.ReactNode;
}

const ClientProviderWrapper: FC<ILayoutComponentProps> = ({ children }) => {
  return <Provider store={store}>{children}</Provider>;
};

export default ClientProviderWrapper;
