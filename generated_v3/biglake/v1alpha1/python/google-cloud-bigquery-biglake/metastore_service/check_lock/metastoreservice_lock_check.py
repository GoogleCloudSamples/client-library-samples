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

# [START biglake_v1alpha1_metastoreservice_check_lock]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_biglake_v1alpha1

client = bigquery_biglake_v1alpha1.MetastoreServiceClient()


def check_lock(
    location_id: str,
    project_id: str,
    catalog_id: str,
    database_id: str,
    lock_id: str,
) -> None:
    """Check the status of a lock in BigLake Metastore.

    Args:
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        project_id: The Google Cloud project ID.
        catalog_id: The identifier of the catalog (for example, 'example-catalog').
        database_id: The identifier of the database (for example, 'example-database').
        lock_id: The server-generated ID of the lock (for example, '1234567890').
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"catalogs/{catalog_id}/databases/{database_id}/locks/{lock_id}"
    )

    request = bigquery_biglake_v1alpha1.CheckLockRequest(name=name)

    try:
        response = client.check_lock(request=request)
        print(f"Lock name: {response.name}")
        print(f"Lock state: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to check lock {lock_id} in project {project_id}, "
            f"location {location_id}, catalog {catalog_id}, database {database_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END biglake_v1alpha1_metastoreservice_check_lock]