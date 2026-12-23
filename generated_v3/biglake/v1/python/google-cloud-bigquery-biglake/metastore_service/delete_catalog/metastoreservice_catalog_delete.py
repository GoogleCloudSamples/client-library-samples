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

# [START biglake_v1_metastoreservice_catalog_delete]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_biglake_v1

client = bigquery_biglake_v1.MetastoreServiceClient()


def delete_catalog(location_id: str, catalog_id: str, project_id: str) -> None:
    """Use the delete_catalog method

    Args:
        location_id: The Google Cloud region where the catalog is located (for example, 'us-central1').
        catalog_id: The caller-chosen ID of the catalog to delete (for example, 'catalog123').
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"

    try:
        response = client.delete_catalog(name=name)
        print(f"Deleted catalog: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteCatalog request failed for catalog {catalog_id} "
            f"in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END biglake_v1_metastoreservice_catalog_delete]