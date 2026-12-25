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

# [START saasservicemgmt_v1beta1_saasdeployments_release_delete]
import sys

import google.api_core.exceptions
from google.cloud import saasplatform_saasservicemgmt_v1beta1

client = saasplatform_saasservicemgmt_v1beta1.SaasDeploymentsClient()


def delete_release(project_id: str, location_id: str, release_id: str) -> None:
    """Delete a release.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location/region ID.
        release_id: The identifier of the release to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/releases/{release_id}"

    request = saasplatform_saasservicemgmt_v1beta1.DeleteReleaseRequest(name=name)

    try:
        client.delete_release(request=request)
        print(f"Deleted release: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete release {release_id} in project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END saasservicemgmt_v1beta1_saasdeployments_release_delete]