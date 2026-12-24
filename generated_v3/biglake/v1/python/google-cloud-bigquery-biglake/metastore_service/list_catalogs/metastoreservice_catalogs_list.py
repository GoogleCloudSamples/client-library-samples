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

# [START biglake_v1_metastoreservice_catalogs_list]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_biglake_v1

client = bigquery_biglake_v1.MetastoreServiceClient()


def list_catalogs(location_id: str, project_id: str) -> None:
    """Lists BigLake catalogs in a location.

    Args:
        location_id: The Google Cloud region or location (for example, 'us-central1').
        project_id: The Google Cloud project ID.
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        request = bigquery_biglake_v1.ListCatalogsRequest(parent=parent)
        response = client.list_catalogs(request=request)

        for catalog in response:
            print(f"Catalog name: {catalog.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to list catalogs for project_id={project_id} location_id={location_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END biglake_v1_metastoreservice_catalogs_list]