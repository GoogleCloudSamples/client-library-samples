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

# [START biglake_v1_icebergcatalogservice_failover_iceberg_catalog]
import sys

import google.api_core.exceptions
from google.cloud import biglake_v1

client = biglake_v1.IcebergCatalogServiceClient()


def failover_iceberg_catalog(
    project_id: str, catalog_id: str, primary_replica: str
) -> None:
    """Fail over an Iceberg catalog to a designated secondary replica region.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        catalog_id: The user-specified ID of an existing Iceberg catalog (for example, 'example-catalog').
        primary_replica: The region assigned as the new primary replica region (for example, 'us-east1').
    """
    name = f"projects/{project_id}/catalogs/{catalog_id}"

    request = biglake_v1.FailoverIcebergCatalogRequest(
        name=name,
        primary_replica=primary_replica,
    )

    try:
        response = client.failover_iceberg_catalog(request=request)
        print(f"Catalog ID: {catalog_id}")
        print(f"Primary Replica: {primary_replica}")
        print(f"Replication Time: {response.replication_time}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to failover Iceberg catalog (project_id={project_id}, catalog_id={catalog_id}, primary_replica={primary_replica}): {error}",
            file=sys.stderr,
        )
        raise
# [END biglake_v1_icebergcatalogservice_failover_iceberg_catalog]