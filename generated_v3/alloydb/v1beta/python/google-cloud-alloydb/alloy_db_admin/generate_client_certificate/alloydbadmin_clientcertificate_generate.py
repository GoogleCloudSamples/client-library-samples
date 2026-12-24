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

# [START alloydb_v1beta_alloydbadmin_generate_client_certificate]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1beta

client = alloydb_v1beta.AlloyDBAdminClient()


def generate_client_certificate(
    project_id: str, location_id: str, cluster_id: str, public_key: str
) -> None:
    """Generates an AlloyDB client certificate signed by the cluster CA.

    Args:
        project_id: The Google Cloud project ID where the AlloyDB cluster resides.
        location_id: The Google Cloud region where the AlloyDB cluster is located (for example, 'us-central1').
        cluster_id: The ID of the existing AlloyDB cluster (for example, 'example-cluster').
        public_key: PEM-encoded public key from the client to be signed by the Cluster CA.
    """
    parent = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"

    request = alloydb_v1beta.GenerateClientCertificateRequest(
        parent=parent,
        public_key=public_key,
    )

    try:
        response = client.generate_client_certificate(request=request)
        print("Generated client certificate successfully.")
        print(f"Certificate chain length: {len(response.pem_certificate_chain)}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to generate client certificate for project_id={project_id}, location_id={location_id}, cluster_id={cluster_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1beta_alloydbadmin_generate_client_certificate]