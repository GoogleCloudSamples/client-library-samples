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

# [START biglake_v1_metastoreservice_catalog_get]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_biglake_v1

client = bigquery_biglake_v1.MetastoreServiceClient()


def get_catalog(location_id: str, catalog_id: str, project_id: str) -> None:
    """Get a BigLake catalog.

    Args:
        location_id: The Google Cloud region where the BigLake catalog is located (for example, 'us-central1').
        catalog_id: The identifier of the BigLake catalog (for example, 'example-catalog').
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"

    request = bigquery_biglake_v1.GetCatalogRequest(
        name=name,
    )

    try:
        response = client.get_catalog(request=request)
        print(f"Retrieved catalog: {response.name}")
        print(f"Creation date: {response.create_time}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: Failed to get catalog {catalog_id} in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END biglake_v1_metastoreservice_catalog_get]