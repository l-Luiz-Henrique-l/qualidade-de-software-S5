import {
  Cog6ToothIcon,
  InboxIcon,
  PowerIcon,
  UserCircleIcon
} from "@heroicons/react/24/solid";
import {
  Card,
  List,
  ListItem,
  ListItemPrefix,
  Typography
} from "@material-tailwind/react";
import React from "react";
import { Link } from "react-router-dom";

const Sidebar = () => {
  return (
    <Card className="lg:h-[calc(100vh-2rem)] sm:w-full  lg:max-w-[20rem] m-2 p-4 bg-primary shadow-xl shadow-white-900/5 ">
      <List>
        <ListItem>
          <ListItemPrefix>
            <InboxIcon className="h-5 w-5 text-white" />
          </ListItemPrefix>
          <Typography variant="h8" color="white">
            Profile
          </Typography>

        </ListItem>
        <ListItem>
          <ListItemPrefix>
            <UserCircleIcon className="h-5 w-5 text-white" />
          </ListItemPrefix>
          <Typography variant="h8" color="white">
            Pets
          </Typography>
        </ListItem>
        <ListItem>
          <ListItemPrefix>
            <Cog6ToothIcon className="h-5 w-5 text-white" />
          </ListItemPrefix>
          <Typography variant="h8" color="white">
            <Link to="#id">Sidebar</Link>
          </Typography>
        </ListItem>
        <ListItem>
          <ListItemPrefix>
            <PowerIcon className="h-5 w-5 text-white" />
          </ListItemPrefix>
          <Typography variant="h8" color="white">
            <Link to="/shelter/home/#pets">
              Sidebar
            </Link>

          </Typography>
        </ListItem>
      </List>
    </Card>
  );
}

export default Sidebar