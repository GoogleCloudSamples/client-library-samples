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

# [START biglake_v1alpha1_metastoreservice_catalog_delete]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_biglake_v1alpha1

client = bigquery_biglake_v1alpha1.MetastoreServiceClient()


def delete_catalog(location_id: str, catalog_id: str, project_id: str) -> None:
    """Deletes an existing BigLake catalog.

    Args:
        location_id: The Google Cloud region where the catalog is located.
        catalog_id: The ID of the catalog to delete.
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"

    try:
        response = client.delete_catalog(name=name)
        print(f"Deleted catalog: {response.name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: DeleteCatalog request failed for catalog {catalog_id} in location {location_id} and project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END biglake_v1alpha1_metastoreservice_catalog_delete]