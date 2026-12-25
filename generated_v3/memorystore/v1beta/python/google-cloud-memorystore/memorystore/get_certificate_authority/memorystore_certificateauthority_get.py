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

# [START memorystore_v1beta_memorystore_certificateauthority_get]
import sys

import google.api_core.exceptions
from google.cloud import memorystore_v1beta

client = memorystore_v1beta.MemorystoreClient(transport="rest")


def get_certificate_authority(
    project_id: str, location_id: str, instance_id: str
) -> None:
    """Retrieves the certificate authority for a Memorystore instance.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        instance_id: ID of the Memorystore instance (for example, 'example-instance-id').
    """
    name = f"projects/{project_id}/locations/{location_id}/instances/{instance_id}"
    request = memorystore_v1beta.GetCertificateAuthorityRequest(name=name)

    try:
        response = client.get_certificate_authority(request=request)
        print(f"Retrieved certificate authority: {response}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get certificate authority for project={project_id}, "
            f"location={location_id}, instance={instance_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END memorystore_v1beta_memorystore_certificateauthority_get]