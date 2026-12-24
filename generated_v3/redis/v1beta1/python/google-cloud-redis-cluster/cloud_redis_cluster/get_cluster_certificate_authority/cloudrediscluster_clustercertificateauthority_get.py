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

# [START redis_v1beta1_cloudrediscluster_clustercertificateauthority_get]
import sys

import google.api_core.exceptions
from google.cloud import redis_cluster_v1beta1

client = redis_cluster_v1beta1.CloudRedisClusterClient()


def get_cluster_certificate_authority(
    project_id: str, location_id: str, cluster_id: str
) -> None:
    """Retrieves the certificate authority details for a Redis cluster.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Redis cluster is located (for example, 'us-central1').
        cluster_id: The identifier of the Redis cluster. Sourced from an existing Redis cluster.
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}/certificateAuthority"

    request = redis_cluster_v1beta1.GetClusterCertificateAuthorityRequest(
        name=name,
    )

    try:
        response = client.get_cluster_certificate_authority(request=request)
        print(f"Certificate authority resource name: {response.name}")
        if response.managed_server_ca:
            print(f"CA certificate chains: {len(response.managed_server_ca.ca_certs)}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get cluster certificate authority for project_id={project_id} location_id={location_id} cluster_id={cluster_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END redis_v1beta1_cloudrediscluster_clustercertificateauthority_get]