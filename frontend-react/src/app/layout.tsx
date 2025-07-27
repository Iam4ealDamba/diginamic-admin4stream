import "./globals.css";
import type { Metadata } from "next";

import { ToastContainer } from "react-toastify";

import ClientProviderWrapper from "@/wrapper/client-provider-wrapper";

export const metadata: Metadata = {
  title: "Admin4Stream",
  description: "Admin4Stream",
};

export default function RootLayout({
  children,
}: Readonly<{
  children: React.ReactNode;
}>) {
  return (
    <html lang="fr" data-theme="mytheme">
      <body>
        <ClientProviderWrapper>
          {children}
          <ToastContainer
            position="top-right"
            autoClose={3000}
            hideProgressBar
            newestOnTop
            closeOnClick
            theme="light"
          />
        </ClientProviderWrapper>
      </body>
    </html>
  );
}
