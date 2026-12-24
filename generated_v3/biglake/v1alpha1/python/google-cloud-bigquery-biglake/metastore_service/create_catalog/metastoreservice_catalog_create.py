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

# [START biglake_v1alpha1_metastoreservice_catalog_create]
import sys

from google.api_core.exceptions import GoogleAPICallError
from google.cloud import bigquery_biglake_v1alpha1


def create_catalog(location_id: str, catalog_id: str, project_id: str) -> None:
    """Creates a BigLake catalog in MetastoreService.

    Args:
        location_id: The Google Cloud region where the catalog is created (for example, 'us-central1').
        catalog_id: The caller-specified ID to use for the catalog (for example, 'example_catalog').
        project_id: The Google Cloud project ID.
    """
    client = bigquery_biglake_v1alpha1.MetastoreServiceClient()

    catalog = bigquery_biglake_v1alpha1.Catalog()
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        response = client.create_catalog(
            parent=parent,
            catalog=catalog,
            catalog_id=catalog_id,
        )
        print(f"Created catalog: {response.name}")
        print(f"Create time: {response.create_time}")
    except GoogleAPICallError as e:
        print(
            f"error: failed to create catalog '{catalog_id}' in project '{project_id}' "
            f"location '{location_id}': {e}",
            file=sys.stderr,
        )
        raise
# [END biglake_v1alpha1_metastoreservice_catalog_create]