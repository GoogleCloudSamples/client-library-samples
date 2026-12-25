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

# [START certificatemanager_v1_certificatemanager_certificateissuanceconfig_get]
import sys

import google.api_core.exceptions
from google.cloud import certificate_manager_v1

client = certificate_manager_v1.CertificateManagerClient()


def get_certificate_issuance_config(
    project_id: str, location_id: str, certificate_issuance_config_id: str
) -> None:
    """Use the get_certificate_issuance_config method

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for
          example, 'us-central1')
        certificate_issuance_config_id: ID of the CertificateIssuanceConfig (for
          example, 'example-certificateissuanceconfig-id')
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"certificateIssuanceConfigs/{certificate_issuance_config_id}"
    )

    try:
        response = client.get_certificate_issuance_config(name=name)
        print(f"Retrieved certificate issuance config: {response.name}")
        print(f"Rotation window percentage: {response.rotation_window_percentage}")
        print(f"Key algorithm: {response.key_algorithm.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get certificate issuance config "
            f"project_id={project_id} location_id={location_id} "
            f"certificate_issuance_config_id={certificate_issuance_config_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END certificatemanager_v1_certificatemanager_certificateissuanceconfig_get]