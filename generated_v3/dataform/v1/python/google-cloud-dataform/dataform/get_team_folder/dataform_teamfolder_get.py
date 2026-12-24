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

# [START dataform_v1_dataform_teamfolder_get]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1

client = dataform_v1.DataformClient()


def get_team_folder(project_id: str, location_id: str, team_folder_id: str) -> None:
    """Use the get_team_folder method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the Dataform team folder.
        team_folder_id: The server-generated ID of the Dataform team folder, obtained from creating or searching team folders.
    """
    name = f"projects/{project_id}/locations/{location_id}/teamFolders/{team_folder_id}"

    request = dataform_v1.GetTeamFolderRequest(name=name)

    try:
        response = client.get_team_folder(request=request)
        print(f"Retrieved team folder: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetTeamFolder request failed for team folder {team_folder_id} "
            f"in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dataform_v1_dataform_teamfolder_get]