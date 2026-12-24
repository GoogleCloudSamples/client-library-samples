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

# [START saasservicemgmt_v1beta1_saasdeployments_unitkind_update]
import sys

import google.api_core.exceptions
from google.cloud import saasplatform_saasservicemgmt_v1beta1
from google.protobuf import field_mask_pb2

client = saasplatform_saasservicemgmt_v1beta1.SaasDeploymentsClient()


def update_unit_kind(project_id: str, location_id: str, unit_kind_id: str) -> None:
    """Updates an existing UnitKind resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location.
        unit_kind_id: The identifier of the UnitKind to update.
    """
    unit_kind = saasplatform_saasservicemgmt_v1beta1.UnitKind(
        name=f"projects/{project_id}/locations/{location_id}/unitKinds/{unit_kind_id}",
        labels={"environment": "production"},
    )
    update_mask = field_mask_pb2.FieldMask(paths=["labels"])

    try:
        response = client.update_unit_kind(
            unit_kind=unit_kind,
            update_mask=update_mask,
        )
        if hasattr(response, "result"):
            response = response.result()
        print(f"Updated unit kind: {response.name}")
        print(f"Labels: {dict(response.labels)}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update unit kind {unit_kind_id} in {project_id}/{location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END saasservicemgmt_v1beta1_saasdeployments_unitkind_update]