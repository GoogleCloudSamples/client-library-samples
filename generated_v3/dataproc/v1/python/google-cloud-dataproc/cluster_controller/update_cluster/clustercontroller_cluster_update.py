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

# [START dataproc_v1_clustercontroller_cluster_update]
import sys

import google.api_core.exceptions
from google.cloud import dataproc_v1
from google.protobuf import field_mask_pb2


def update_cluster(project_id: str, region: str, cluster_name: str) -> None:
    """Update labels on an existing Dataproc cluster.

    Args:
        project_id: The Google Cloud project ID that hosts the cluster.
        region: The Dataproc region where the cluster is located (for example, 'us-central1').
        cluster_name: The name of the Dataproc cluster to update.
    """
    client = dataproc_v1.ClusterControllerClient(
        client_options={"api_endpoint": f"{region}-dataproc.googleapis.com:443"}
    )

    cluster = dataproc_v1.Cluster(labels={"env": "test"})
    update_mask = field_mask_pb2.FieldMask(paths=["labels"])

    try:
        operation = client.update_cluster(
            project_id=project_id,
            region=region,
            cluster_name=cluster_name,
            cluster=cluster,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated cluster: {response.cluster_name}")
        print(f"Labels: {dict(response.labels)}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update cluster {cluster_name} in {project_id}/{region}: {e}",
            file=sys.stderr,
        )
        raise
# [END dataproc_v1_clustercontroller_cluster_update]