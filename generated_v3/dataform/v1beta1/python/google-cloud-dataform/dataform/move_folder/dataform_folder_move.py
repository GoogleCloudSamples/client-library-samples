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

# [START dataform_v1beta1_dataform_move_folder]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1beta1


def move_folder(
    project_id: str,
    location_id: str,
    source_folder_id: str,
    destination_folder_id: str,
) -> None:
    """Moves a folder to another containing folder in Dataform.

    Args:
        project_id: Google Cloud project ID.
        location_id: Dataform region (for example, us-central1).
        source_folder_id: Identifier of the source Folder to move.
        destination_folder_id: Identifier of the destination Folder to move into.
    """
    client = dataform_v1beta1.DataformClient()

    name = f"projects/{project_id}/locations/{location_id}/folders/{source_folder_id}"
    destination_containing_folder = f"projects/{project_id}/locations/{location_id}/folders/{destination_folder_id}"

    request = dataform_v1beta1.MoveFolderRequest(
        name=name,
        destination_containing_folder=destination_containing_folder,
    )

    try:
        # MoveFolder is a long-running operation; wait for resolution.
        operation = client.move_folder(request=request)
        # Update operation result type because the API returns a Folder proto
        # rather than google.protobuf.Empty.
        operation._result_type = dataform_v1beta1.Folder
        response = operation.result()
        print(f"Moved folder successfully: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resources exist and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: MoveFolder request failed for source folder {source_folder_id} "
            f"to destination {destination_folder_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dataform_v1beta1_dataform_move_folder]