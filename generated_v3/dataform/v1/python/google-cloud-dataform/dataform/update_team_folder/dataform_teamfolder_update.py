# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START dataform_v1_dataform_teamfolder_update]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1
from google.protobuf import field_mask_pb2


def update_team_folder(project_id: str, location_id: str, team_folder_id: str) -> None:
    """Updates a Dataform team folder.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the team folder.
        team_folder_id: The server-generated ID of the Dataform team folder to update. Read this from an existing team folder.
    """
    client = dataform_v1.DataformClient()

    team_folder = dataform_v1.TeamFolder(
        name=f"projects/{project_id}/locations/{location_id}/teamFolders/{team_folder_id}",
        display_name=f"Updated Team Folder {team_folder_id}",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = client.update_team_folder(
            team_folder=team_folder,
            update_mask=update_mask,
        )
        print(f"Updated team folder: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateTeamFolder request failed for team folder {team_folder_id} "
            f"in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dataform_v1_dataform_teamfolder_update]