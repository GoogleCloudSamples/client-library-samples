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

# [START sqladmin_v1beta4_sqlinstancesservice_entraidcertificates_list]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def list_entra_id_certificates(project: str, instance_id: str) -> None:
    """Lists Microsoft Entra ID certificates for a Cloud SQL instance.

    Args:
        project: The Google Cloud project ID where the Cloud SQL instance resides.
        instance_id: The ID of an existing Cloud SQL instance configured with Microsoft Entra ID integration.
    """
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")

    request = sqladmin_v1beta4.SqlInstancesListEntraIdCertificatesRequest(
        project=project,
        instance=instance_id,
    )

    try:
        response = client.list_entra_id_certificates(request=request)
        print("Active Version:", response.active_version)
        print("Certificate Count:", len(response.certs))
        for certificate in response.certs:
            print("Common Name:", certificate.common_name)
            print("Create Time:", certificate.create_time)
            print("Expiration Time:", certificate.expiration_time)
            print("SHA1 Fingerprint:", certificate.sha1_fingerprint)
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list Entra ID certificates for project={project}, instance={instance_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlinstancesservice_entraidcertificates_list]