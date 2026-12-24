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

# [START container_v1_clustermanager_set_legacy_abac]
import sys

import google.api_core.exceptions
from google.cloud import container_v1

client = container_v1.ClusterManagerClient()


def set_legacy_abac(project_id: str, location_id: str, cluster_id: str) -> None:
    """Configure legacy Attribute-Based Access Control (ABAC) for a cluster.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud zone or region of the cluster.
        cluster_id: The name of the cluster.
    """
    # Disable legacy ABAC to enforce Kubernetes Role-Based Access Control (RBAC)
    enabled = False

    cluster_name = (
        f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"
    )
    request = container_v1.SetLegacyAbacRequest(
        name=cluster_name,
        enabled=enabled,
    )

    try:
        operation = client.set_legacy_abac(request=request)
        print(f"Legacy ABAC update operation initiated: {operation.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to set legacy ABAC for project_id={project_id}, "
            f"location_id={location_id}, cluster_id={cluster_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END container_v1_clustermanager_set_legacy_abac]