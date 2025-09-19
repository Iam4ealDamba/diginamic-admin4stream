"use client";

import { executeToast } from "@/components/toast/toast.component";
import { customAxiosClient } from "@/services/axios.service";
import WrapperComponent from "@/wrapper/wrapper";
import { getCookie } from "cookies-next";
import { FC, useEffect, useState } from "react";

interface IHomePageProps {}

const HomePage: FC<IHomePageProps> = ({}) => {
  // Hooks
  const [stats, setStats] = useState({});

  // Functions
  const fetchStats = async () => {
    const response = await customAxiosClient
      .get("/api/dashboard/stats", {
        headers: { Authorization: `Bearer ${getCookie("JTS")}` },
      })
      .then((res) => res.data);
    if (response.code === 200) {
      setStats(response.data);
      console.log(response);
    } else executeToast(response.message, "error");
  };

  // Effects
  useEffect(() => {
    // fetchStats();
  }, []);

  return (    
    <WrapperComponent>
      <div className="p-6 space-y-8">
        {/* Header */}
        <div>
          <h1 className="text-3xl font-bold">Tableau de bord</h1>
          <p className="text-gray-500">Vue d’ensemble de votre plateforme</p>
        </div>

        {/* Stats */}
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
          <div className="stat bg-base-100 shadow-lg rounded-2xl">
            <div className="stat-title">Films</div>
            <div className="stat-value text-primary">320</div>
            <div className="stat-desc">+12 ce mois</div>
          </div>
          <div className="stat bg-base-100 shadow-lg rounded-2xl">
            <div className="stat-title">Séries</div>
            <div className="stat-value text-secondary">128</div>
            <div className="stat-desc">+5 ce mois</div>
          </div>
          <div className="stat bg-base-100 shadow-lg rounded-2xl">
            <div className="stat-title">Membres</div>
            <div className="stat-value text-accent">845</div>
            <div className="stat-desc">+30 cette semaine</div>
          </div>
        </div>

        {/* Recent activity */}
        <div className="card bg-base-100 shadow-lg rounded-2xl">
          <div className="card-body">
            <h2 className="card-title">Activité récente</h2>
            <ul className="divide-y divide-base-200">
              <li className="py-3 flex justify-between">
                <span>🎬 Nouveau film ajouté : Inception</span>
                <span className="text-sm text-gray-500">Il y a 2h</span>
              </li>
              <li className="py-3 flex justify-between">
                <span>📺 Nouvelle série ajoutée : Stranger Things</span>
                <span className="text-sm text-gray-500">Hier</span>
              </li>
              <li className="py-3 flex justify-between">
                <span>👤 Nouvel utilisateur : Jean Dupont</span>
                <span className="text-sm text-gray-500">Il y a 3 jours</span>
              </li>
            </ul>
          </div>
        </div>
      </div>
    </WrapperComponent>
  );
};

export default HomePage;
