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

# [START privateca_v1_certificateauthorityservice_certificate_get]
import sys

import google.api_core.exceptions
from google.cloud.security import privateca_v1

client = privateca_v1.CertificateAuthorityServiceClient()


def get_certificate(
    project_id: str, location_id: str, ca_pool_id: str, certificate_id: str
) -> None:
    """Use the get_certificate method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location of the CA pool.
        ca_pool_id: The caller-specified identifier of the CA pool.
        certificate_id: The identifier of the certificate, which may be caller-specified or server-generated.
    """
    name = f"projects/{project_id}/locations/{location_id}/caPools/{ca_pool_id}/certificates/{certificate_id}"

    request = privateca_v1.GetCertificateRequest(name=name)

    try:
        response = client.get_certificate(request=request)
        print(f"Certificate: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetCertificate request failed for certificate {certificate_id} in CA pool {ca_pool_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END privateca_v1_certificateauthorityservice_certificate_get]