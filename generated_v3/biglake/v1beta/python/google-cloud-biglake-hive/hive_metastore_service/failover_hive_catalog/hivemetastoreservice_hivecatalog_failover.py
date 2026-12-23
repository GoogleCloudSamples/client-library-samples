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

# [START biglake_v1beta_hivemetastoreservice_failover_hive_catalog]
import sys

import google.api_core.exceptions
from google.cloud import biglake_hive_v1beta


def failover_hive_catalog(
    project_id: str, catalog_id: str, primary_replica: str
) -> None:
    """Fails over a Hive catalog to a new primary replica.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        catalog_id: The ID of the catalog (for example, 'example-catalog-id').
        primary_replica: The secondary replica region to promote to primary (for example, 'us-east1').
    """
    client = biglake_hive_v1beta.HiveMetastoreServiceClient()

    name = f"projects/{project_id}/catalogs/{catalog_id}"

    request = biglake_hive_v1beta.FailoverHiveCatalogRequest(
        name=name,
        primary_replica=primary_replica,
    )

    try:
        response = client.failover_hive_catalog(request=request)
        print(
            f"Catalog failover completed for '{name}'. "
            f"Replication time: {response.replication_time}"
        )
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to fail over Hive catalog '{catalog_id}' in project '{project_id}' to primary replica '{primary_replica}': {err}",
            file=sys.stderr,
        )
        raise
# [END biglake_v1beta_hivemetastoreservice_failover_hive_catalog]