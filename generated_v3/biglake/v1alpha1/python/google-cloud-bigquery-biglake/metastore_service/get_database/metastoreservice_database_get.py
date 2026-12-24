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

# [START biglake_v1alpha1_metastoreservice_database_get]
import sys

from google.api_core import exceptions
from google.cloud import bigquery_biglake_v1alpha1


def get_database(
    location_id: str, catalog_id: str, database_id: str, project_id: str
) -> None:
    """Retrieves a BigLake database.

    Args:
        location_id: The Google Cloud region where the service is located (for
          example, 'us-central1').
        catalog_id: ID of the catalog (for example, 'example-catalog-id').
        database_id: ID of the database (for example, 'example-database-id').
        project_id: The Google Cloud project ID.
    """
    client = bigquery_biglake_v1alpha1.MetastoreServiceClient()

    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/catalogs/{catalog_id}/databases/{database_id}"
    )

    try:
        response = client.get_database(name=name)
        print(f"Retrieved database: {response.name}")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get database {database_id} in catalog "
            f"{catalog_id} (project={project_id}, location={location_id}): "
            f"{error}",
            file=sys.stderr,
        )
        raise
# [END biglake_v1alpha1_metastoreservice_database_get]