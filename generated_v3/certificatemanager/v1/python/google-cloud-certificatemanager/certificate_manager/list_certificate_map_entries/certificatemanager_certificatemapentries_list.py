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

# [START certificatemanager_v1_certificatemanager_certificatemapentries_list]
import sys

import google.api_core.exceptions
from google.cloud import certificate_manager_v1

client = certificate_manager_v1.CertificateManagerClient()


def list_certificate_map_entries(project_id: str, location_id: str, certificate_map_id: str) -> None:
    """Lists certificate map entries in a certificate map.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location for the Certificate Map (for example, 'global' or 'us-central1').
        certificate_map_id: The user-provided ID of the CertificateMap (for example, 'example-certificatemap-id').
    """
    parent = f"projects/{project_id}/locations/{location_id}/certificateMaps/{certificate_map_id}"

    request = certificate_manager_v1.ListCertificateMapEntriesRequest(
        parent=parent,
    )

    try:
        page_result = client.list_certificate_map_entries(request=request)
        for entry in page_result:
            print(f"Certificate Map Entry: {entry.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list certificate map entries for project_id={project_id} "
            f"location_id={location_id} certificate_map_id={certificate_map_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END certificatemanager_v1_certificatemanager_certificatemapentries_list]