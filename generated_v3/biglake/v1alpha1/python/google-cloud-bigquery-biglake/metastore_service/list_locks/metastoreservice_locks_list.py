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

# [START biglake_v1alpha1_metastoreservice_locks_list]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_biglake_v1alpha1

client = bigquery_biglake_v1alpha1.MetastoreServiceClient()


def list_locks(location_id: str, catalog_id: str, database_id: str, project_id: str) -> None:
    """List locks in a BigLake database.

    Args:
        location_id: The Google Cloud region where the BigLake metastore is located (for example, 'us-central1').
        catalog_id: ID of the Catalog (for example, 'example-catalog-id').
        database_id: ID of the Database (for example, 'example-database-id').
        project_id: The Google Cloud project ID.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}/databases/{database_id}"
    )

    request = bigquery_biglake_v1alpha1.ListLocksRequest(
        parent=parent,
    )

    try:
        page_result = client.list_locks(request=request)
        locks = list(page_result)
        for lock in locks:
            print(f"Lock name: {lock.name}")
        print(f"Total locks listed: {len(locks)}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list locks in project={project_id} location={location_id} catalog={catalog_id} database={database_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END biglake_v1alpha1_metastoreservice_locks_list]