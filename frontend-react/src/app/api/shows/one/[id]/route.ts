// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||
import { apiRoutes } from "@/models/routes/routes.model";
import { customAxios } from "@/services/axios.service";
import ms from "ms";
import { cookies } from "next/headers";
import { NextRequest, NextResponse } from "next/server";

// ||||||||||||||||||||||||||||| Route ||||||||||||||||||||||||||||||||||||
export const GET = async (
  req: NextRequest,
  {
    params,
  }: {
    params: {
      id: string;
    };
  }
) => {
  try {
    const cookieList = await cookies();
    const token = req.headers.get("Authorization");
    const id = params.id;
    console.log("id", id);
    const route = apiRoutes.shows.base + "/" + id;

    let data = {}; // Data to return

    if (token) {
      // Set token in cookie for 30 minutes
      cookieList.set("JTS", token, {
        expires: new Date(Date.now() + ms("30m")),
      });

      // Set data from response
      data = (
        await customAxios.get(route, {
          headers: { Authorization: `Bearer ${token}` },
        })
      ).data;
    }
    // const data = (await customAxios.get(route)).data;
    return NextResponse.json(data);
  } catch (e) {
    return NextResponse.error();
  }
};
