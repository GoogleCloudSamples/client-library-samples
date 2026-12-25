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

# [START iap_v1_identityawareproxyadminservice_iapsettings_update]
import sys

import google.api_core.exceptions
from google.cloud import iap_v1
from google.protobuf import field_mask_pb2


def update_iap_settings(project_id: str) -> None:
    """Updates Identity-Aware Proxy settings for a project.

    Args:
        project_id: The Google Cloud project ID.
    """
    client = iap_v1.IdentityAwareProxyAdminServiceClient()

    cors_settings = iap_v1.CorsSettings(allow_http_options=True)
    access_settings = iap_v1.AccessSettings(cors_settings=cors_settings)
    iap_settings = iap_v1.IapSettings(
        name=f"projects/{project_id}",
        access_settings=access_settings,
    )
    update_mask = field_mask_pb2.FieldMask(
        paths=["iap_settings.access_settings.cors_settings.allow_http_options"]
    )
    request = iap_v1.UpdateIapSettingsRequest(
        iap_settings=iap_settings,
        update_mask=update_mask,
    )

    try:
        response = client.update_iap_settings(request=request)
        print(f"Resource ID: {response.name}")
        print(
            "Allow HTTP OPTIONS: "
            f"{response.access_settings.cors_settings.allow_http_options}"
        )
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: update_iap_settings failed for project_id={project_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END iap_v1_identityawareproxyadminservice_iapsettings_update]