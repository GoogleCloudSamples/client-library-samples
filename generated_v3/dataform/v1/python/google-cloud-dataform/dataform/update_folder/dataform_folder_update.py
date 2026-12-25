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

# [START dataform_v1_dataform_folder_update]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1
from google.protobuf import field_mask_pb2

client = dataform_v1.DataformClient()


def update_folder(project_id: str, location_id: str, folder_id: str) -> None:
    """Updates an existing Dataform folder.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region ID.
        folder_id: The server-generated ID of the Dataform folder to update.
    """
    folder = dataform_v1.Folder(
        name=f"projects/{project_id}/locations/{location_id}/folders/{folder_id}",
        display_name="Updated Example Folder",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = client.update_folder(folder=folder, update_mask=update_mask)
        print(f"Updated folder: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the folder exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateFolder request failed for folder {folder_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dataform_v1_dataform_folder_update]