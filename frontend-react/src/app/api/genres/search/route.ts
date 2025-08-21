import { customAxios } from "@/services/axios.service";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||
import { apiRoutes } from "@/models/routes/routes.model";
import { NextRequest, NextResponse } from "next/server";
import { cookies } from "next/headers";
import ms from "ms";

// ||||||||||||||||||||||||||||| Route ||||||||||||||||||||||||||||||||||||
export const POST = async (req: NextRequest) => {
  try {
    const cookieList = await cookies();
    const token = req.headers.get("Authorization");
    const { name } = await req.json();
    const route = apiRoutes.genres.search;

    let data = {}; // Data to return

    if (token) {
      // Set token in cookie for 30 minutes
      cookieList.set("JTS", token, {
        expires: new Date(Date.now() + ms("30m")),
      });

      // Set data from response
      data = (
        await customAxios.post(
          route,
          { name },
          {
            headers: { Authorization: `Bearer ${token}` },
          }
        )
      ).data;
    }
    // const data = (await customAxios.post(route, { name })).data;
    return NextResponse.json(data);
  } catch (e) {
    console.log("An error occured: ", e);
    return NextResponse.error();
  }
};
