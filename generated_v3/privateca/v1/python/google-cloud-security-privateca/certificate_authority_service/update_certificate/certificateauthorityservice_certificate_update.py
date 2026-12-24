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

# [START privateca_v1_certificateauthorityservice_certificate_update]
import sys

import google.api_core.exceptions
from google.cloud.security import privateca_v1
from google.protobuf import field_mask_pb2

client = privateca_v1.CertificateAuthorityServiceClient()


def update_certificate(
    project_id: str, location_id: str, ca_pool_id: str, certificate_id: str
) -> None:
    """Updates labels on an existing certificate.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region/location.
        ca_pool_id: The ID of the CA pool containing the certificate.
        certificate_id: The ID of the certificate to update.
    """
    certificate_name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"caPools/{ca_pool_id}/certificates/{certificate_id}"
    )

    update_mask = field_mask_pb2.FieldMask(paths=["labels"])
    certificate = privateca_v1.Certificate(
        name=certificate_name,
        labels={"env": "test"},
    )

    request = privateca_v1.UpdateCertificateRequest(
        certificate=certificate,
        update_mask=update_mask,
    )

    try:
        response = client.update_certificate(request=request)
        print(f"Updated certificate: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the target certificate exists and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateCertificate request failed for certificate {certificate_id} "
            f"in CA pool {ca_pool_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END privateca_v1_certificateauthorityservice_certificate_update]