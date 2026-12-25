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

# [START dataform_v1_dataform_folder_delete]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1

client = dataform_v1.DataformClient()


def delete_folder(project_id: str, location_id: str, folder_id: str) -> None:
    """Deletes a Dataform folder.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (region) ID.
        folder_id: The server-generated ID of the Dataform folder to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/folders/{folder_id}"

    try:
        client.delete_folder(name=name)
        print(f"Deleted folder: {name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: DeleteFolder request failed for folder {folder_id} in location {location_id} and project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END dataform_v1_dataform_folder_delete]