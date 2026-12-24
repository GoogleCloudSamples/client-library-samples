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

# [START networksecurity_v1_intercept_interceptendpointgroupassociation_update]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1
from google.protobuf import field_mask_pb2

client = network_security_v1.InterceptClient()


def update_intercept_endpoint_group_association(
    project_id: str,
    location_id: str,
    intercept_endpoint_group_association_id: str,
) -> None:
    """Updates an intercept endpoint group association.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location of the intercept endpoint group association (typically 'global').
        intercept_endpoint_group_association_id: The ID of the intercept endpoint group association to update.
    """
    association_name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"interceptEndpointGroupAssociations/{intercept_endpoint_group_association_id}"
    )

    intercept_endpoint_group_association = (
        network_security_v1.InterceptEndpointGroupAssociation(
            name=association_name,
            labels={"env": "example"},
        )
    )
    update_mask = field_mask_pb2.FieldMask(paths=["labels"])

    try:
        operation = client.update_intercept_endpoint_group_association(
            intercept_endpoint_group_association=intercept_endpoint_group_association,
            update_mask=update_mask,
        )
        print("Waiting for operation to complete...")
        response = operation.result()
        print(f"Updated association: {response.name}")
        print(f"Labels: {dict(response.labels)}")
    except (
        google.api_core.exceptions.GoogleAPICallError,
        google.api_core.exceptions.RetryError,
    ) as error:
        print(
            f"error: failed to update intercept endpoint group association "
            f"{intercept_endpoint_group_association_id} in project {project_id}, "
            f"location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1_intercept_interceptendpointgroupassociation_update]