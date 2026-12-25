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

# [START saasservicemgmt_v1beta1_saasdeployments_unitkind_delete]
import sys

import google.api_core.exceptions
from google.cloud import saasplatform_saasservicemgmt_v1beta1

client = saasplatform_saasservicemgmt_v1beta1.SaasDeploymentsClient()


def delete_unit_kind(project_id: str, location_id: str, unit_kind_id: str) -> None:
    """Deletes a unit kind.

    Args:
        project_id: The Google Cloud project ID hosting the unit kind.
        location_id: The Google Cloud location where the unit kind is located.
        unit_kind_id: The user-defined identifier of the unit kind to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/unitKinds/{unit_kind_id}"

    try:
        client.delete_unit_kind(name=name)
        print(f"Deleted unit kind: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete unit kind {unit_kind_id} in project={project_id} location={location_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END saasservicemgmt_v1beta1_saasdeployments_unitkind_delete]