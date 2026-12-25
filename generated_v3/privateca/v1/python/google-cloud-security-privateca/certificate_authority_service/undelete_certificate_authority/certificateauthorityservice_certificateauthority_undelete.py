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

# [START privateca_v1_certificateauthorityservice_undelete_certificate_authority]
import sys

import google.api_core.exceptions
from google.cloud.security import privateca_v1

client = privateca_v1.CertificateAuthorityServiceClient()


def undelete_certificate_authority(
    project_id: str,
    location_id: str,
    ca_pool_id: str,
    certificate_authority_id: str,
) -> None:
    """Use the undelete_certificate_authority method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the CA pool and certificate authority reside (for example, 'us-central1').
        ca_pool_id: The user-provided ID of the CA pool.
        certificate_authority_id: The user-provided ID of the certificate authority to undelete.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/caPools/{ca_pool_id}/certificateAuthorities/{certificate_authority_id}"
    )

    request = privateca_v1.UndeleteCertificateAuthorityRequest(
        name=name,
    )

    try:
        operation = client.undelete_certificate_authority(request=request)
        certificate_authority = operation.result()
        print(f"Undeleted Certificate Authority: {certificate_authority.name}")
        print(f"State: {certificate_authority.state.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.FailedPrecondition as e:
        print(
            "Error: Check that the certificate authority is in a DELETED state"
            f" and within the grace period: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            "Error: UndeleteCertificateAuthority operation failed for certificate"
            f" authority {certificate_authority_id} in CA pool {ca_pool_id},"
            f" location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END privateca_v1_certificateauthorityservice_undelete_certificate_authority]