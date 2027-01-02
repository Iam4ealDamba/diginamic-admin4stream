// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||
import { apiRoutes } from "@/models/routes/routes.model";
import { serverClient } from "@/services/axios.service";
import ms from "ms";
import { cookies } from "next/headers";
import { NextRequest, NextResponse } from "next/server";

// ||||||||||||||||||||||||||||| Route ||||||||||||||||||||||||||||||||||||
export const PUT = async (req: NextRequest) => {
  try {
    const cookieList = await cookies();
    const token = req.headers.get("Authorization");
    const id = req.nextUrl.searchParams.get("id");
    const route = apiRoutes.auth.updatePassword + `/${id}`;
    const body = await req.json();

    let data = {};

    if (token) {
      cookieList.set("JTS", token, {
        expires: new Date(Date.now() + ms("30m")),
      });
      data = (
        await serverClient.put(route, body, {
          headers: { Authorization: `Bearer ${token}` },
        })
      ).data;
    }

    return NextResponse.json(data);
  } catch (e) {
    return NextResponse.error();
  }
};
