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

// [START networksecurity_v1_sserealmservice_sacrealm_create]

import (
	"context"
	"fmt"
	"io"
	"strings"

	networksecurity "cloud.google.com/go/networksecurity/apiv1"
	networksecuritypb "cloud.google.com/go/networksecurity/apiv1/networksecuritypb"
)

// createSacRealm creates a new SACRealm resource.
func createSacRealm(ctx context.Context, w io.Writer, projectID string, sacRealmID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	sacRealm := &networksecuritypb.SACRealm{
		SecurityService: networksecuritypb.SACRealm_PALO_ALTO_PRISMA_ACCESS,
	}

	client, err := networksecurity.NewSSERealmClient(ctx)
	if err != nil {
		return fmt.Errorf("networksecurity.NewSSERealmClient: %w", err)
	}
	defer client.Close()

	req := &networksecuritypb.CreateSACRealmRequest{
		Parent:     parent,
		SacRealmId: sacRealmID,
		SacRealm:   sacRealm,
	}

	op, err := client.CreateSACRealm(ctx, req)
	if err != nil {
		return fmt.Errorf("client.CreateSACRealm: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		if !op.Done() || !strings.Contains(err.Error(), "mismatched message type") {
			return fmt.Errorf("op.Wait: %w", err)
		}
		resp, err = client.GetSACRealm(ctx, &networksecuritypb.GetSACRealmRequest{
			Name: fmt.Sprintf("%s/sacRealms/%s", parent, sacRealmID),
		})
		if err != nil {
			return fmt.Errorf("client.GetSACRealm: %w", err)
		}
	}

	fmt.Fprintf(w, "Created SACRealm: %s\n", resp.GetName())
	if resp.GetCreateTime() != nil {
		fmt.Fprintf(w, "Create Time: %s\n", resp.GetCreateTime().AsTime())
	}
	fmt.Fprintf(w, "Security Service: %s\n", resp.GetSecurityService())
	fmt.Fprintf(w, "State: %s\n", resp.GetState())
	return nil
}

// [END networksecurity_v1_sserealmservice_sacrealm_create]