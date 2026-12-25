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

# [START biglake_v1alpha1_metastoreservice_database_create]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_biglake_v1alpha1

client = bigquery_biglake_v1alpha1.MetastoreServiceClient()


def create_database(location_id: str, catalog_id: str, database_id: str, project_id: str) -> None:
    """Use the create_database method

    Args:
        location_id: The Google Cloud region where the resources are located (for example, 'us-central1').
        catalog_id: The ID of the BigLake catalog (for example, 'default_catalog').
        database_id: The caller-chosen ID to use for the database (for example, 'default_database').
        project_id: The Google Cloud project ID.
    """
    parent = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"
    database = bigquery_biglake_v1alpha1.Database(
        type_=bigquery_biglake_v1alpha1.Database.Type.HIVE,
    )

    try:
        response = client.create_database(
            parent=parent,
            database_id=database_id,
            database=database,
        )
        print(f"Created database: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Verify that the database ID is unique in the catalog: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the parent catalog exists and the location is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateDatabase request failed for database {database_id} in catalog {catalog_id}, project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
# [END biglake_v1alpha1_metastoreservice_database_create]