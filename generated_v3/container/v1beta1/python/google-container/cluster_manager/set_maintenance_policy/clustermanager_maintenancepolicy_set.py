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

# [START container_v1beta1_clustermanager_set_maintenance_policy]
import sys
import time

import google.api_core.exceptions
from google.cloud import container_v1beta1

client = container_v1beta1.ClusterManagerClient()


def set_maintenance_policy(project_id: str, zone: str, cluster_id: str) -> None:
    """Sets the maintenance policy for an existing GKE cluster.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        zone: The Google Compute Engine zone where the cluster is located (for example, 'us-central1-c').
        cluster_id: The name or ID of the GKE cluster (for example, 'example-cluster').
    """
    try:
        # Intentional exception to single-target update rules: execute GetCluster
        # first to retrieve the concurrency control token (resource_version).
        cluster = client.get_cluster(
            project_id=project_id,
            zone=zone,
            cluster_id=cluster_id,
        )
        resource_version = cluster.maintenance_policy.resource_version

        daily_window = container_v1beta1.DailyMaintenanceWindow(start_time="03:00")
        window = container_v1beta1.MaintenanceWindow(daily_maintenance_window=daily_window)
        maintenance_policy = container_v1beta1.MaintenancePolicy(
            window=window,
            resource_version=resource_version,
        )

        operation = client.set_maintenance_policy(
            project_id=project_id,
            zone=zone,
            cluster_id=cluster_id,
            maintenance_policy=maintenance_policy,
        )

        while operation.status != container_v1beta1.Operation.Status.DONE:
            time.sleep(5)
            operation = client.get_operation(
                project_id=project_id,
                zone=zone,
                operation_id=operation.name,
            )

        print(
            f"Maintenance policy updated. Operation: {operation.name}, status: {operation.status.name}"
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to set maintenance policy for project_id={project_id}, zone={zone}, cluster_id={cluster_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END container_v1beta1_clustermanager_set_maintenance_policy]