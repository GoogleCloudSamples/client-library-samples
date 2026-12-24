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

# [START networksecurity_v1_firewallactivation_projectfirewallendpoint_update]
import sys

from google.api_core import retry
import google.api_core.exceptions
from google.cloud import network_security_v1
from google.protobuf import field_mask_pb2


def update_project_firewall_endpoint(
    project_id: str, location_id: str, firewall_endpoint_id: str
) -> None:
    """Updates firewall endpoint labels in a project.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location of the firewall endpoint.
        firewall_endpoint_id: The ID of the project firewall endpoint to update.
    """
    client = network_security_v1.FirewallActivationClient()

    update_mask = field_mask_pb2.FieldMask(paths=["labels"])
    endpoint_name = (
        f"projects/{project_id}/locations/{location_id}/firewallEndpoints/"
        f"{firewall_endpoint_id}"
    )
    firewall_endpoint = network_security_v1.FirewallEndpoint(
        name=endpoint_name,
        labels={"environment": "production"},
    )

    # Firewall endpoints in creation state return 409 Conflict/Aborted until ready.
    retry_policy = retry.Retry(
        predicate=lambda exc: isinstance(
            exc,
            (
                google.api_core.exceptions.Conflict,
                google.api_core.exceptions.Aborted,
                google.api_core.exceptions.AlreadyExists,
                google.api_core.exceptions.ServiceUnavailable,
            ),
        )
        or getattr(exc, "code", None) in (409, 503),
        initial=5.0,
        maximum=30.0,
        multiplier=2.0,
        deadline=900.0,
    )

    try:
        operation = client.update_project_firewall_endpoint(
            firewall_endpoint=firewall_endpoint,
            update_mask=update_mask,
            retry=retry_policy,
        )
        response = operation.result()
        print(f"Updated firewall endpoint: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except (
        google.api_core.exceptions.GoogleAPICallError,
        google.api_core.exceptions.RetryError,
    ) as e:
        print(
            "Error: UpdateProjectFirewallEndpoint request failed for firewall"
            f" endpoint {firewall_endpoint_id} in location {location_id} and"
            f" project {project_id}: {e}",
            file=sys.stderr,
        )
# [END networksecurity_v1_firewallactivation_projectfirewallendpoint_update]