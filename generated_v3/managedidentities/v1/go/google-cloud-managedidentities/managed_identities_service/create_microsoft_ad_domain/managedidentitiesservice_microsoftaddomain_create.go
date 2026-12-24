// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START managedidentities_v1_managedidentitiesservice_microsoftaddomain_create]

import (
	"context"
	"fmt"
	"io"

	managedidentities "cloud.google.com/go/managedidentities/apiv1"
	"cloud.google.com/go/managedidentities/apiv1/managedidentitiespb"
)

// createMicrosoftAdDomain provisions a new Microsoft Active Directory domain.
func createMicrosoftAdDomain(ctx context.Context, w io.Writer, projectID string, domainName string) error {
	parent := fmt.Sprintf("projects/%s/locations/global", projectID)
	domain := &managedidentitiespb.Domain{
		Name:            fmt.Sprintf("projects/%s/locations/global/domains/%s", projectID, domainName),
		Locations:       []string{"us-central1"},
		ReservedIpRange: "10.0.0.0/24",
	}

	client, err := managedidentities.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient: %w", err)
	}
	defer client.Close()

	req := &managedidentitiespb.CreateMicrosoftAdDomainRequest{
		Parent:     parent,
		DomainName: domainName,
		Domain:     domain,
	}

	op, err := client.CreateMicrosoftAdDomain(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateMicrosoftAdDomain: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Created domain: %s\n", resp.GetName())
	return nil
}

// [END managedidentities_v1_managedidentitiesservice_microsoftaddomain_create]