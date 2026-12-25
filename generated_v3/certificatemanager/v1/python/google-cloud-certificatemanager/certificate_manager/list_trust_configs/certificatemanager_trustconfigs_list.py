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

# [START certificatemanager_v1_certificatemanager_trustconfigs_list]
import sys

import google.api_core.exceptions
from google.cloud import certificate_manager_v1

client = certificate_manager_v1.CertificateManagerClient()


def list_trust_configs(project_id: str, location_id: str) -> None:
    """Lists trust configurations in a specified Google Cloud project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'global' or 'us-central1').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        request = certificate_manager_v1.ListTrustConfigsRequest(
            parent=parent,
        )
        page_result = client.list_trust_configs(request=request)

        for trust_config in page_result:
            print(f"Trust config name: {trust_config.name}")
            print(f"Create time: {trust_config.create_time}")
            print(f"Description: {trust_config.description}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list trust configs for project={project_id}, location={location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END certificatemanager_v1_certificatemanager_trustconfigs_list]