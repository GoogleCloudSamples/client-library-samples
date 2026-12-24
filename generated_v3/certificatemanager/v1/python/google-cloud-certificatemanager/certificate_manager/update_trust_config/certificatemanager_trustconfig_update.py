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

# [START certificatemanager_v1_certificatemanager_trustconfig_update]
import sys

import google.api_core.exceptions
from google.cloud import certificate_manager_v1
from google.protobuf import field_mask_pb2

client = certificate_manager_v1.CertificateManagerClient()


def update_trust_config(
    project_id: str, location_id: str, trust_config_id: str
) -> None:
    """Updates an existing TrustConfig resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'global').
        trust_config_id: The identifier of the existing TrustConfig to update.
    """
    trust_config = certificate_manager_v1.TrustConfig(
        name=f"projects/{project_id}/locations/{location_id}/trustConfigs/{trust_config_id}",
        description="Updated description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_trust_config(
            trust_config=trust_config,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated TrustConfig: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update TrustConfig '{trust_config_id}' in project '{project_id}', location '{location_id}': {error}",
            file=sys.stderr,
        )
        raise


# [END certificatemanager_v1_certificatemanager_trustconfig_update]