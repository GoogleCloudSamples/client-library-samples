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

# [START dataform_v1beta1_dataform_folder_create]
import sys
import uuid

import google.api_core.exceptions
from google.cloud import dataform_v1beta1


def create_folder(project_id: str, location_id: str) -> None:
    """Creates a new folder in Dataform.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the service is located (for
          example, 'us-central1').
    """
    client = dataform_v1beta1.DataformClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    folder = dataform_v1beta1.Folder(
        display_name=f"example-folder-{uuid.uuid4().hex[:8]}"
    )

    try:
        response = client.create_folder(
            parent=parent,
            folder=folder,
        )
        print(f"Created folder: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Verify that the folder does not already exist or specify a unique identifier: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateFolder request failed for project {project_id} in location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dataform_v1beta1_dataform_folder_create]