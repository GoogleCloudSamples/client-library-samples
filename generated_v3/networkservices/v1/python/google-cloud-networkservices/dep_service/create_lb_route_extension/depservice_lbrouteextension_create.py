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

# [START networkservices_v1_depservice_lbrouteextension_create]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1
from google.protobuf import duration_pb2


def create_lb_route_extension(
    project_id: str,
    location_id: str,
    lb_route_extension_id: str,
    forwarding_rule_id: str,
    backend_service_id: str,
) -> None:
    """Creates a Service Extensions LB route extension resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location or region where resources are provisioned.
        lb_route_extension_id: Client-assigned identifier for the new LbRouteExtension resource.
        forwarding_rule_id: Identifier of the existing Compute Engine forwarding rule to attach the extension to.
        backend_service_id: Identifier of the existing Compute Engine backend service hosting the extension service.
    """
    client = network_services_v1.DepServiceClient()

    scope = "global" if location_id == "global" else f"regions/{location_id}"
    forwarding_rule_uri = (
        f"https://www.googleapis.com/compute/v1/projects/{project_id}/{scope}/forwardingRules/{forwarding_rule_id}"
    )
    backend_service_uri = (
        f"https://www.googleapis.com/compute/v1/projects/{project_id}/{scope}/backendServices/{backend_service_id}"
    )

    parent = f"projects/{project_id}/locations/{location_id}"

    extension = network_services_v1.ExtensionChain.Extension(
        name="ext1",
        authority="ext1.example.com",
        service=backend_service_uri,
        timeout=duration_pb2.Duration(nanos=100_000_000),
        fail_open=False,
    )
    match_condition = network_services_v1.ExtensionChain.MatchCondition(
        cel_expression="true"
    )
    chain = network_services_v1.ExtensionChain(
        name="chain1",
        match_condition=match_condition,
        extensions=[extension],
    )
    lb_route_extension = network_services_v1.LbRouteExtension(
        load_balancing_scheme=network_services_v1.LoadBalancingScheme.INTERNAL_MANAGED,
        forwarding_rules=[forwarding_rule_uri],
        extension_chains=[chain],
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
            f"Error: Verify that the route extension ID does not already exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the parent resource, forwarding rule, and backend service exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateLbRouteExtension request failed for route extension {lb_route_extension_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END networkservices_v1_depservice_lbrouteextension_create]