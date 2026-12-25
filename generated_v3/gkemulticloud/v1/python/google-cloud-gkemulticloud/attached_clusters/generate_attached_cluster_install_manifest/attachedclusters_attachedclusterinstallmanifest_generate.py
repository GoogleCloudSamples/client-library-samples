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

# [START gkemulticloud_v1_attachedclusters_generate_attached_cluster_install_manifest]
import sys

import google.api_core.exceptions
from google.cloud import gke_multicloud_v1


def generate_attached_cluster_install_manifest(
    project_id: str, location_id: str, attached_cluster_id: str
) -> None:
    """Generates an install manifest for an attached cluster.

    Args:
        project_id: The Google Cloud project ID where the attached cluster resides (for example, 'example-project-id').
        location_id: The Google Cloud region where the attached cluster resides (for example, 'us-west1').
        attached_cluster_id: The client-provided identifier for the AttachedCluster. Must be 1-63 characters consisting of lowercase alphanumeric characters or hyphens. If importing an existing Fleet membership, this must match the Membership ID.
    """
    client = gke_multicloud_v1.AttachedClustersClient(
        client_options={"api_endpoint": f"{location_id}-gkemulticloud.googleapis.com"}
    )
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        server_config = client.get_attached_server_config(
            name=f"{parent}/attachedServerConfig"
        )
        enabled_versions = [
            v.version
            for v in server_config.valid_versions
            if v.enabled and not v.end_of_life
        ]
        if not enabled_versions:
            enabled_versions = [
                v.version for v in server_config.valid_versions if v.enabled
            ]
        platform_version = enabled_versions[-1]

        request = gke_multicloud_v1.GenerateAttachedClusterInstallManifestRequest(
            parent=parent,
            attached_cluster_id=attached_cluster_id,
            platform_version=platform_version,
        )
        response = client.generate_attached_cluster_install_manifest(request=request)
        print("Successfully generated attached cluster install manifest.")
        print(f"Manifest content:\n{response.manifest}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to generate attached cluster install manifest for project={project_id}, location={location_id}, attached_cluster_id={attached_cluster_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END gkemulticloud_v1_attachedclusters_generate_attached_cluster_install_manifest]