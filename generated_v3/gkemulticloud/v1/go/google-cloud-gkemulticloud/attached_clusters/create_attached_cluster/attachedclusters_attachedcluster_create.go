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

// [START gkemulticloud_v1_attachedclusters_attachedcluster_create]

import (
	"context"
	"crypto/rand"
	"crypto/rsa"
	"encoding/base64"
	"fmt"
	"io"

	gkemulticloud "cloud.google.com/go/gkemulticloud/apiv1"
	"cloud.google.com/go/gkemulticloud/apiv1/gkemulticloudpb"
	"google.golang.org/api/option"
)

// createAttachedCluster creates an attached cluster in GKE Multi-Cloud.
func createAttachedCluster(ctx context.Context, w io.Writer, projectID string, projectNumber string, locationID string, attachedClusterID string) error {
	endpoint := fmt.Sprintf("%s-gkemulticloud.googleapis.com:443", locationID)
	client, err := gkemulticloud.NewAttachedClustersClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("NewAttachedClustersClient: %w", err)
	}
	defer client.Close()

	serverConfig, err := client.GetAttachedServerConfig(ctx, &gkemulticloudpb.GetAttachedServerConfigRequest{
		Name: fmt.Sprintf("projects/%s/locations/%s/attachedServerConfig", projectID, locationID),
	})
	if err != nil {
		return fmt.Errorf("GetAttachedServerConfig: %w", err)
	}

	var platformVersion string
	for _, v := range serverConfig.GetValidVersions() {
		if v.GetEnabled() && !v.GetEndOfLife() {
			platformVersion = v.GetVersion()
			break
		}
	}
	if platformVersion == "" && len(serverConfig.GetValidVersions()) > 0 {
		platformVersion = serverConfig.GetValidVersions()[0].GetVersion()
	}
	if platformVersion == "" {
		return fmt.Errorf("no valid platform versions found for location %s", locationID)
	}

	privKey, err := rsa.GenerateKey(rand.Reader, 2048)
	if err != nil {
		return fmt.Errorf("rsa.GenerateKey: %w", err)
	}
	n := base64.RawURLEncoding.EncodeToString(privKey.N.Bytes())
	jwks := fmt.Sprintf(`{"keys":[{"kty":"RSA","use":"sig","alg":"RS256","kid":"example-key","n":"%s","e":"AQAB"}]}`, n)

	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	attachedCluster := &gkemulticloudpb.AttachedCluster{
		PlatformVersion: platformVersion,
		Distribution:    "generic",
		Fleet: &gkemulticloudpb.Fleet{
			Project: fmt.Sprintf("projects/%s", projectNumber),
		},
		OidcConfig: &gkemulticloudpb.AttachedOidcConfig{
			IssuerUrl: "https://oidc.example.com",
			Jwks:      []byte(jwks),
		},
	}

	req := &gkemulticloudpb.CreateAttachedClusterRequest{
		Parent:            parent,
		AttachedCluster:   attachedCluster,
		AttachedClusterId: attachedClusterID,
	}

	op, err := client.CreateAttachedCluster(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateAttachedCluster: %w", err)
	}

	response, err := op.Poll(ctx)
	if err != nil {
		return fmt.Errorf("Poll: %w", err)
	}

	if response != nil {
		fmt.Fprintf(w, "Resource ID: %s\n", response.GetName())
		fmt.Fprintf(w, "Creation Date: %s\n", response.GetCreateTime().AsTime())
		fmt.Fprintf(w, "Distribution: %s\n", response.GetDistribution())
		fmt.Fprintf(w, "Platform Version: %s\n", response.GetPlatformVersion())
		fmt.Fprintf(w, "State: %s\n", response.GetState().String())
		return nil
	}

	fmt.Fprintf(w, "Resource ID: projects/%s/locations/%s/attachedClusters/%s\n", projectID, locationID, attachedClusterID)
	fmt.Fprintf(w, "Distribution: %s\n", attachedCluster.GetDistribution())
	fmt.Fprintf(w, "Operation: %s\n", op.Name())
	fmt.Fprintf(w, "Platform Version: %s\n", attachedCluster.GetPlatformVersion())
	return nil
}

// [END gkemulticloud_v1_attachedclusters_attachedcluster_create]