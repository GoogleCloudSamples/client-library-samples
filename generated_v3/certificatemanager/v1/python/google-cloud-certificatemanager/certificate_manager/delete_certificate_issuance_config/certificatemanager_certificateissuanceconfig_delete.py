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

# [START certificatemanager_v1_certificatemanager_certificateissuanceconfig_delete]
import sys

import google.api_core.exceptions
from google.cloud import certificate_manager_v1

client = certificate_manager_v1.CertificateManagerClient()


def delete_certificate_issuance_config(
    project_id: str, location_id: str, certificate_issuance_config_id: str
) -> None:
    """Delete a certificate issuance config.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (for example, 'global' or a
          supported region) of the CertificateIssuanceConfig.
        certificate_issuance_config_id: The caller-chosen ID of the
          CertificateIssuanceConfig to delete.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"certificateIssuanceConfigs/{certificate_issuance_config_id}"
    )

    try:
        # DeleteCertificateIssuanceConfig returns a long-running operation.
        operation = client.delete_certificate_issuance_config(name=name)
        operation.result()
        print(f"Deleted certificate issuance config: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete certificate issuance config {certificate_issuance_config_id} "
            f"in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END certificatemanager_v1_certificatemanager_certificateissuanceconfig_delete]