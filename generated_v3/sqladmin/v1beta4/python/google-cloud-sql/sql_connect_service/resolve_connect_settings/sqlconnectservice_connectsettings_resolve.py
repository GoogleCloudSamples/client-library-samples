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

# [START sqladmin_v1beta4_sqlconnectservice_resolve_connect_settings]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4

client = sqladmin_v1beta4.SqlConnectServiceClient(transport="rest")


def resolve_connect_settings(location: str, dns_name: str) -> None:
    """Resolve connection settings for a Cloud SQL instance.

    Args:
        location: The Google Cloud region where the Cloud SQL instance is located (for example, 'us-central1').
        dns_name: Server-generated DNS name of the Cloud SQL instance to resolve connect settings for.
    """
    request = sqladmin_v1beta4.ResolveConnectSettingsRequest(
        dns_name=dns_name,
        location=location,
    )

    try:
        response = client.resolve_connect_settings(request=request)
        print(f"Resolved connect settings for DNS name: {response.dns_name}")
        print(f"Region: {response.region}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to resolve connect settings for location={location} dns_name={dns_name}: {e}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlconnectservice_resolve_connect_settings]