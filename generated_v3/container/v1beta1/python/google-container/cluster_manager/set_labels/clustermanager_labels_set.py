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

# [START container_v1beta1_clustermanager_set_labels]
import sys

import google.api_core.exceptions
from google.cloud import container_v1beta1

client = container_v1beta1.ClusterManagerClient()


def set_labels(project_id: str, location_id: str, cluster_id: str) -> None:
    """Updates labels on an existing Google Kubernetes Engine cluster.

    Args:
        project_id: The Google Cloud project ID hosting the cluster.
        location_id: The Google Cloud location (region or zone) where the cluster resides.
        cluster_id: The ID of the GKE cluster.
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"

    try:
        # Retrieve the current cluster configuration to obtain the label fingerprint
        get_request = container_v1beta1.GetClusterRequest(name=name)
        cluster = client.get_cluster(request=get_request)
        label_fingerprint = cluster.label_fingerprint

        # Preserve existing labels and append or update a label entry
        resource_labels = dict(cluster.resource_labels)
        resource_labels["environment"] = "test"

        request = container_v1beta1.SetLabelsRequest(
            name=name,
            resource_labels=resource_labels,
            label_fingerprint=label_fingerprint,
        )

        operation = client.set_labels(request=request)
        print(f"Operation Name: {operation.name}")
        print(f"Operation Type: {operation.operation_type.name}")
        print(f"Status: {operation.status.name}")
        print(f"Target Link: {operation.target_link}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to set labels for project_id={project_id} "
            f"location_id={location_id} cluster_id={cluster_id}: {error.message}",
            file=sys.stderr,
        )
        raise
# [END container_v1beta1_clustermanager_set_labels]