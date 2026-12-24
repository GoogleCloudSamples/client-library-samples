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

# [START dataplex_v1_catalogservice_aspecttype_get]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.CatalogServiceClient()


def get_aspect_type(location_id: str, aspect_type_id: str, project_id: str) -> None:
    """Retrieves an aspect type from the Dataplex catalog.

    Args:
        location_id: The Google Cloud location ID where the aspect type is located.
        aspect_type_id: The identifier of the aspect type to retrieve, chosen when the aspect type was created.
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}/locations/{location_id}/aspectTypes/{aspect_type_id}"

    try:
        response = client.get_aspect_type(name=name)
        print(f"Retrieved aspect type: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the aspect type exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetAspectType request failed for aspect type {aspect_type_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dataplex_v1_catalogservice_aspecttype_get]