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

# [START retail_v2alpha_catalogservice_catalogs_list]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha

client = retail_v2alpha.CatalogServiceClient()


def list_catalogs(project_id: str, location_id: str) -> None:
    """Use the list_catalogs method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The geographic location where catalogs are hosted.
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = retail_v2alpha.ListCatalogsRequest(parent=parent)

    try:
        pager = client.list_catalogs(request=request)
        for catalog in pager:
            print(f"Catalog name: {catalog.name}")
            print(f"Display name: {catalog.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the parent resource exists and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListCatalogs request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2alpha_catalogservice_catalogs_list]