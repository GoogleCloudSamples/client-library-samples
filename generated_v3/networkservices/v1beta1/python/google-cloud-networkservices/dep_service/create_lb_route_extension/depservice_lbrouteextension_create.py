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

# [START networkservices_v1beta1_depservice_lbrouteextension_create]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1beta1


def create_lb_route_extension(
    project_id: str,
    location_id: str,
    lb_route_extension_id: str,
    forwarding_rule_id: str,
    backend_service_id: str,
) -> None:
    """Creates an LbRouteExtension resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location where the resource is located.
        lb_route_extension_id: Caller-chosen ID of the LbRouteExtension resource to create.
        forwarding_rule_id: Identifier of an existing Compute Engine forwarding rule.
        backend_service_id: Identifier of an existing Compute Engine backend service.
    """
    client = network_services_v1beta1.DepServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}"

    if location_id == "global":
        forwarding_rule = (
            f"projects/{project_id}/global/forwardingRules/{forwarding_rule_id}"
        )
        backend_service = (
            f"https://www.googleapis.com/compute/v1/projects/{project_id}/"
            f"global/backendServices/{backend_service_id}"
        )
    else:
        forwarding_rule = (
            f"projects/{project_id}/regions/{location_id}/"
            f"forwardingRules/{forwarding_rule_id}"
        )
        backend_service = (
            f"https://www.googleapis.com/compute/v1/projects/{project_id}/"
            f"regions/{location_id}/backendServices/{backend_service_id}"
        )

    extension = network_services_v1beta1.ExtensionChain.Extension(
        name="extension-1",
        authority="ext.example.com",
        service=backend_service,
        timeout="0.1s",
    )
    match_condition = network_services_v1beta1.ExtensionChain.MatchCondition(
        cel_expression='request.headers["host"] == "example.com"',
    )
    extension_chain = network_services_v1beta1.ExtensionChain(
        name="extension-chain-1",
        match_condition=match_condition,
        extensions=[extension],
    )

    lb_route_extension = network_services_v1beta1.LbRouteExtension(
        load_balancing_scheme=network_services_v1beta1.LoadBalancingScheme.INTERNAL_MANAGED,
        forwarding_rules=[forwarding_rule],
        extension_chains=[extension_chain],
    )

    try:
        operation = client.create_lb_route_extension(
            parent=parent,
            lb_route_extension_id=lb_route_extension_id,
            lb_route_extension=lb_route_extension,
        )
        response = operation.result()
        print(f"Created LB route extension: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Verify that the resource ID is unique and not already in use: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateLbRouteExtension request failed for {lb_route_extension_id} "
            f"in location {location_id} of project {project_id}: {e}",
            file=sys.stderr,
        )
# [END networkservices_v1beta1_depservice_lbrouteextension_create]